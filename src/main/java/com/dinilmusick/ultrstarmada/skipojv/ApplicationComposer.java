package com.dinilmusick.ultrstarmada.skipojv;

import com.dinilmusick.ultrstarmada.floksjv.ComponentRegistry;
import com.dinilmusick.ultrstarmada.frnljv.StateStore;
import com.dinilmusick.ultrstarmada.gutjv.GutUtils;
import com.dinilmusick.ultrstarmada.kloksjv.CapabilityRegistry;
import com.dinilmusick.ultrstarmada.krnljv.KernelRegistry;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class ApplicationComposer {
    public static final String VERSION = "0.1.0";

    private final String name;
    private final KernelRegistry kernel;
    private final StateStore store;
    private final CapabilityRegistry capabilities;
    private final ComponentRegistry components;
    private final List<String> modules = new CopyOnWriteArrayList<>();

    public ApplicationComposer(String name) {
        this.name = GutUtils.normalizeSlug(name);
        GutUtils.invariant(!this.name.isEmpty(), "Application name is required");
        this.kernel = new KernelRegistry();
        this.store = new StateStore();
        this.capabilities = new CapabilityRegistry(this.kernel);
        this.components = new ComponentRegistry(this.store, this.capabilities);
    }

    public ApplicationComposer mount(String moduleName) {
        String slug = GutUtils.normalizeSlug(moduleName);
        if (!slug.isEmpty() && !modules.contains(slug)) {
            modules.add(slug);
        }
        return this;
    }

    public KernelRegistry getKernel() { return kernel; }
    public StateStore getStore() { return store; }
    public CapabilityRegistry getCapabilities() { return capabilities; }
    public ComponentRegistry getComponents() { return components; }
    public List<String> getModules() { return Collections.unmodifiableList(modules); }

    public Map<String, Object> manifest() {
        return Map.of(
                "name", name,
                "version", VERSION,
                "modules", List.copyOf(modules),
                "intents", kernel.registeredIntents(),
                "capabilities", capabilities.list(),
                "components", components.list()
        );
    }
}
