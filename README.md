# Brick Breaker Game

A classic Brick Breaker game implemented in Java using Swing.

## Features

- **Paddle Control**: Use left and right arrow keys to move the paddle
- **Ball Physics**: Realistic ball bouncing with collision detection
- **Brick Breaking**: Break colorful bricks to score points
- **Lives System**: You have 3 lives - don't let the ball fall!
- **Scoring**: Earn 10 points for each brick destroyed
- **Game States**: Win by breaking all bricks, lose by running out of lives
- **Restart**: Press 'R' to restart the game when it's over

## How to Play

1. **Compile the game**:
   ```bash
   javac *.java
   ```

2. **Run the game**:
   ```bash
   java BrickBreaker
   ```

3. **Controls**:
   - **Left Arrow Key**: Move paddle left
   - **Right Arrow Key**: Move paddle right
   - **R Key**: Restart game (when game over or won)

## Game Rules

- Use the paddle to bounce the ball and break the bricks
- Each brick destroyed gives you 10 points
- You have 3 lives - if the ball falls below the paddle, you lose a life
- Win by breaking all the bricks
- Lose by running out of lives

## Game Structure

- `BrickBreaker.java` - Main game class and entry point
- `GamePanel.java` - Main game logic, rendering, and input handling
- `Paddle.java` - Paddle object with movement logic
- `Ball.java` - Ball object with physics and movement
- `Brick.java` - Brick object with properties

## Technical Details

- Built with Java Swing for graphics
- 60 FPS game loop using Timer
- Collision detection for ball-paddle and ball-brick interactions
- Colorful brick layout with 5 rows and 10 columns
- Smooth paddle movement and ball physics

Enjoy the game!
