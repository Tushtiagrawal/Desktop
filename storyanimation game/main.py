import pygame;

pygame.init()
WIDTH, HEIGHT = 800, 600
screen = pygame.display.set_mode((WIDTH, HEIGHT))
pygame.display.set_caption("Adventure of the Brave Cat")

# 2. Colors (RGB format)
SKY_BLUE = (135, 206, 235)

# 3. The Game Loop
running = True
while running:
    # Check for inputs (mouse clicks, keyboard)
    for event in pygame.event.get():
        if event.type == pygame.QUIT:
            running = False

    # Draw everything on the screen
    screen.fill(SKY_BLUE)
    
    # Update the display
    pygame.display.flip()

pygame.quit()
# Create a simple Character (A Yellow Square for now)
character_surf = pygame.Surface((50, 50))
character_surf.fill((255, 215, 0)) # Gold Color
char_rect = character_surf.get_rect(center=(400, 300))

# Setup Font for the Story
font = pygame.font.SysFont("Arial", 24)
story_text = "Hello! Welcome to my adventure. Press SPACE to continue."
import math # Add this at the very top of your file

# Create a 'Bobbing' effect using time
t = pygame.time.get_ticks() / 200  # Controls speed
bob_offset = math.sin(t) * 10      # Controls height (10 pixels)
char_rect.y = 300 + bob_offset
# 1. Draw the Character
screen.blit(character_surf, char_rect)

# 2. Draw a semi-transparent Text Box at the bottom
text_bg = pygame.Rect(50, 450, 700, 100)
pygame.draw.rect(screen, (0, 0, 0), text_bg) # Black box

# 3. Put the actual text inside the box
text_surface = font.render(story_text, True, (255, 255, 255))
screen.blit(text_surface, (70, 470))
for event in pygame.event.get():
    if event.type == pygame.QUIT:
        running = False
    
    if event.type == pygame.KEYDOWN:
        if event.key == pygame.K_SPACE:
            story_text = "I am lost in the blue forest. Can you help me?"