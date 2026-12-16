package com.dinilmusick.ultrstarmada.skipojv;

import com.dinilmusick.ultrstarmada.floksjv.FloksRuntime;
import com.dinilmusick.ultrstarmada.gutjv.GutStrings;
import java.util.*;
import java.util.function.Function;

public class SkipoApp {
    public record SkipoAppContract(String id, String name, String version) {
        public boolean isValid() { return !GutStrings.isBlank(id) && !GutStrings.isBlank(name); }
    }

    private final SkipoAppContract contract;
    private final FloksRuntime floks = new FloksRuntime();
    private final List<String> layers = List.of("GutJV", "KrnlJV", "FrnlJV", "KloksJV", "FloksJV", "SkipoJV");
    private final Map<String, Map<String, Object>> providers = new LinkedHashMap<>();
    private final Map<String, Function<Object, Object>> tools = new LinkedHashMap<>();
    private final List<String> traces = new ArrayList<>();

    public SkipoApp(SkipoAppContract contract) { this.contract = contract; }
    public FloksRuntime floks() { return floks; }
    public List<String> layers() { return layers; }

    public void registerProvider(String name, String kind, Map<String, Object> config) {
        providers.put(name, Map.of("name", name, "kind", kind, "config", config));
    }
    public Map<String, Object> getProvider(String name) { return providers.get(name); }

    public void registerTool(String name, Function<Object, Object> fn) { tools.put(name, fn); }
    public Object runTask(String toolName, Object arg) {
        traces.add("call:" + toolName);
        return tools.get(toolName).apply(arg);
    }
    public List<String> traces() { return List.copyOf(traces); }

    public Map<String, Object> status() {
        return Map.of("app", contract.name(), "valid", contract.isValid(), "layers", layers.size(), "panels", floks.renderSummary().size());
    }
}
