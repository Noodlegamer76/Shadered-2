package com.noodlegamer76.shadered.gameloader.files;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Header {
    private final Map<String, Object> elements = new HashMap<>();

    @Nullable
    public <T> T getElement(String name) {
        return (T) elements.get(name);
    }

    public void putElement(String name, Object value) {
        elements.put(name, value);
    }
}
