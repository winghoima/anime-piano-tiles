# 🎵 Anime Piano Tiles Game 🎌

<div align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/LibGDX-FF6B6B?style=for-the-badge&logo=libgdx&logoColor=white" alt="LibGDX">
  <img src="https://img.shields.io/badge/Game-Rhythm-9C27B0?style=for-the-badge" alt="Rhythm Game">
  <img src="https://img.shields.io/badge/Anime-12%20Series-FF5722?style=for-the-badge" alt="12 Anime Series">
</div>

<div align="center">
  <h3>🎮 A rhythm game featuring your favorite anime series and music! 🎮</h3>
  <p><em>Press the right keys to the beat while watching epic anime scenes!</em></p>
</div>

---

## ✨ Features

### 🎯 **Core Gameplay**
- **4-Key Rhythm Game**: Use A, S, K, L keys to hit notes in time with the music
- **Hold Notes**: Press and hold keys for sustained notes with visual feedback
- **Precision Scoring**: Perfect, Good, Meh, and Missed hit detection
- **Real-time Accuracy**: Live accuracy percentage and score tracking
- **Streak System**: Build combos for higher scores with streak multipliers

### 🎌 **Anime Content**
- **12 Popular Anime Series**:
  - 🩸 Tokyo Ghoul
  - ⚔️ Attack on Titan (AOT)
  - 🍃 Naruto
  - 🔥 Demon Slayer
  - ⚡ Jujutsu Kaisen (JJK)
  - 🏴‍☠️ One Piece
  - 🦸 My Hero Academia (MHA)
  - 🍀 Black Clover
  - 🔥 Fire Force
  - ⏰ Tokyo Revengers
  - ⚔️ Sword Art Online (SAO)
  - 🤖 Doraemon

### 🎨 **Visual Experience**
- **Anime Video Backgrounds**: Full anime scene videos playing during gameplay
- **Custom Anime Logos**: Beautiful anime-themed UI with official series logos
- **Animated GIFs**: Decorative anime animations in the menu
- **Visual Effects**: Color-coded hit feedback and particle effects
- **Responsive Design**: Smooth animations and transitions

### 🛠️ **Advanced Features**
- **Level Editor**: Create your own beatmaps by playing along with music
- **Multiple Difficulty Speeds**: Different scroll speeds for various skill levels
- **Persistent Data**: Save and load custom beatmaps
- **Fullscreen Support**: Immersive gaming experience
- **Typewriter Effects**: Stylish text animations in results screen

---

## 🎮 How to Play

### **Controls**
- **A Key**: Leftmost lane
- **S Key**: Second lane  
- **K Key**: Third lane
- **L Key**: Rightmost lane

### **Gameplay**
1. **Select an Anime**: Choose from 12 different anime series in the main menu
2. **Hit the Notes**: Press the corresponding key when notes reach the bottom
3. **Hold Long Notes**: Keep keys pressed for sustained notes (bubble-shaped)
4. **Build Streaks**: Hit notes consecutively for higher scores
5. **Aim for Perfect**: Get as close to 100% accuracy as possible!

### **Scoring System**
- **Perfect Hit** (≤50px): 10-15 points + streak bonus
- **Good Hit** (≤80px): 5-10 points + streak bonus  
- **Meh Hit** (≤100px): 0-5 points + streak bonus
- **Missed**: -3 to -10 points (breaks streak)

---

## 🚀 Getting Started

### **Prerequisites**
- Java 8 or higher
- Gradle (included in project)

### **Installation & Running**

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/anime-piano-tiles.git
   cd anime-piano-tiles
   ```

2. **Run the game**
   ```bash
   # Windows
   gradlew.bat desktop:run
   
   # Linux/Mac
   ./gradlew desktop:run
   ```

3. **Build executable JAR**
   ```bash
   gradlew desktop:dist
   ```
   The JAR file will be created in `desktop/build/libs/`

### **System Requirements**
- **OS**: Windows, macOS, or Linux
- **RAM**: 2GB minimum, 4GB recommended
- **Graphics**: OpenGL 2.0 compatible
- **Storage**: 500MB for game files

## 🎵 Technical Details

### **Built With**
- **LibGDX 1.11.0**: Cross-platform game development framework
- **Java**: Core programming language
- **Gradle**: Build automation and dependency management
- **gdx-video**: Video playback support for anime backgrounds
- **FreeType**: Custom font rendering

### **Key Components**
- **VideoPlayer**: Handles anime scene video playback
- **Music System**: Audio management and synchronization
- **Key Detection**: Precise input handling with timing windows
- **Serialization**: Save/load custom beatmaps
- **Asset Management**: Efficient loading of game resources

---

## 🎨 Screenshots

<div align="center">
  <p><em>Gameplay with anime video background and rhythm notes</em></p>
  <p><em>Song selection menu with anime logos</em></p>
  <p><em>Results screen with accuracy and streak statistics</em></p>
</div>

---

## 🤝 Contributing

Contributions are welcome! Here are some ways you can help:

- 🐛 **Report Bugs**: Found an issue? Open an issue with details
- 💡 **Feature Requests**: Have ideas for new features? Let us know!
- 🎵 **New Songs**: Add more anime series and music
- 🎨 **Art Assets**: Improve UI/UX with better graphics
- 📝 **Documentation**: Help improve this README or add code comments

### **Development Setup**
1. Fork the repository
2. Create a feature branch: `git checkout -b feature/amazing-feature`
3. Make your changes and test thoroughly
4. Commit your changes: `git commit -m 'Add amazing feature'`
5. Push to the branch: `git push origin feature/amazing-feature`
6. Open a Pull Request

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 🙏 Acknowledgments

- **LibGDX Community** for the amazing game development framework
- **Anime Studios** for creating the incredible series featured in this game
- **Open Source Contributors** who made this project possible
- **Java Community** for keeping me awake till 3 AM (as quoted in the game! ☕)

---

## 📞 Contact

**Developer**: hoiwing the great  
**Project**: Anime Piano Tiles Game  
**Quote**: *"i love java"* - hoiwing the great

---

<div align="center">
  <p><strong>Made with ❤️ and lots of ☕ by a Java enthusiast</strong></p>
  <p><em>Enjoy the rhythm, embrace the anime! 🎌🎵</em></p>
</div>
