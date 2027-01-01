// Static directories expose sources for debugging, including the repository root.
// Do not recursively watch them: Kotlin/Wasm build caches can exhaust Linux's
// inotify limit. Webpack still watches its module dependencies for rebuilds.
if (config.devServer && config.devServer.static) {
    const directories = Array.isArray(config.devServer.static)
        ? config.devServer.static
        : [config.devServer.static];
    config.devServer.static = directories.map(directory =>
        typeof directory === "string"
            ? { directory, watch: false }
            : { ...directory, watch: false }
    );
}
