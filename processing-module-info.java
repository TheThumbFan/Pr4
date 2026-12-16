module order.processing {
    requires java.base;
    requires transitive order.storage;

    exports org.example.processing;
}
