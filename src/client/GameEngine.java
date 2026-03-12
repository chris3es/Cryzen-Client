package com.cryzen.client;

/**
 * Game Engine
 * Core engine for rendering and game loop
 */
public class GameEngine {
    
    private boolean running;
    private long lastFrameTime;
    private int fps;
    private RenderEngine renderEngine;
    private InputHandler inputHandler;
    
    public GameEngine() {
        this.running = false;
        this.fps = 120;
        this.renderEngine = new RenderEngine();
        this.inputHandler = new InputHandler();
    }
    
    public void initialize() {
        System.out.println("Initializing Game Engine...");
        renderEngine.initialize();
        inputHandler.initialize();
        System.out.println("Game Engine initialized!");
    }
    
    public void start() {
        running = true;
        gameLoop();
    }
    
    public void stop() {
        running = false;
    }
    
    private void gameLoop() {
        System.out.println("Starting game loop...");
        
        while (running) {
            long startTime = System.nanoTime();
            
            // Update
            update();
            
            // Render
            render();
            
            // Handle input
            inputHandler.process();
            
            // Frame timing
            long endTime = System.nanoTime();
            long frameTime = (endTime - startTime) / 1_000_000; // Convert to ms
            
            long targetFrameTime = 1000 / fps;
            if (frameTime < targetFrameTime) {
                try {
                    Thread.sleep(targetFrameTime - frameTime);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        
        cleanup();
    }
    
    private void update() {
        // Update game logic
    }
    
    private void render() {
        renderEngine.render();
    }
    
    private void cleanup() {
        System.out.println("Cleaning up Game Engine...");
        renderEngine.cleanup();
        inputHandler.cleanup();
    }
    
    public RenderEngine getRenderEngine() {
        return renderEngine;
    }
    
    public InputHandler getInputHandler() {
        return inputHandler;
    }
    
    public void setFPS(int fps) {
        this.fps = fps;
    }
    
    public int getFPS() {
        return fps;
    }
}