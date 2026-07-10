package com.dgiakeimis.library_management_app;

import javafx.scene.Scene;

public abstract class SceneCreator {
    protected int width;
    protected int height;

    public SceneCreator(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public abstract Scene createScene();
}