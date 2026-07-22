# 🌐 Electromagnetic Wave Simulator

A desktop application built using **Java Swing** that visualizes the propagation of an electromagnetic wave. The simulator demonstrates the relationship between the **Electric Field (E)**, **Magnetic Field (B)**, and the **direction of wave propagation**, while allowing users to interactively modify wave properties in real time.

---

## ✨ Features

- 🌊 Real-time electromagnetic wave animation
- ⚡ Electric Field (E) visualization
- 🧲 Magnetic Field (B) represented using ⊙ (out of screen) and ⊗ (into screen)
- 🎛 Adjustable amplitude
- 📈 Adjustable frequency
- 🚀 Adjustable propagation speed
- ▶ Start simulation
- ⏸ Pause simulation
- 🔄 Reset simulation
- 📊 Live wave properties panel
- 📖 Physics legend
- 🌙 Modern dark-themed user interface
- 🖥️ Executable JAR support

---

## 🛠️ Technologies Used

- Java
- Java Swing
- Java AWT
- Object-Oriented Programming (OOP)

---

## 📂 Project Structure

```text
src
│
├── app
│   └── Main.java
│
├── model
│   └── Wave.java
│
└── ui
    ├── SimulatorFrame.java
    ├── WavePanel.java
    └── ControlPanel.java
```

---

## ⚙️ Physics Behind the Project

This simulator demonstrates the fundamental characteristics of an electromagnetic wave.

- **Electric Field (E)** oscillates along the **Y-axis**
- **Magnetic Field (B)** oscillates along the **Z-axis**
- The wave propagates along the **X-axis**
- The electric and magnetic fields remain mutually perpendicular, and both are perpendicular to the direction of propagation.

### Magnetic Field Symbols

| Symbol | Meaning |
|--------|---------|
| ⊙ | Magnetic field coming **out of the screen** |
| ⊗ | Magnetic field going **into the screen** |

---

## 🚀 Running the Project

### Option 1 — Run the Executable JAR

```bash
java -jar EMWaveSimulator.jar
```

### Option 2 — Run from Source

1. Clone the repository

```bash
git clone https://github.com/VoidArchitects/EMWaveSimulator.git
```

2. Open the project using VS Code, IntelliJ IDEA, Eclipse, or any Java IDE.

3. Run

```text
app/Main.java
```

---

## 🎮 Controls

| Control | Function |
|---------|----------|
| Amplitude Slider | Changes the wave amplitude |
| Frequency Slider | Changes the wave frequency |
| Speed Slider | Controls animation speed |
| Start | Starts or resumes the simulation |
| Pause | Pauses the simulation |
| Reset | Restores the initial state |

---

## 🧠 Concepts Demonstrated

- Electromagnetic Wave Propagation
- Java Swing GUI Development
- Java AWT Graphics
- Timer-Based Animation
- Event-Driven Programming
- Object-Oriented Programming (OOP)

---

## 📸 Screenshots

### Main Interface

<img width="1720" height="1205" alt="Main Interface" src="https://github.com/user-attachments/assets/a308f0ff-6f1b-49b1-a330-45a257fde33b"/>

### Interactive Controls

<img width="1720" height="1200" alt="Control Panel" src="https://github.com/user-attachments/assets/5a0872c2-71bf-49ca-be7a-a3e12562ab64"/>

---

## 👥 Team Members

| Name | Contribution |
|------|--------------|
| **Krishna Tiwari** | Project Design, Software Architecture, Java Development, GUI Design, Animation Logic, Physics Simulation, GitHub Repository |
| **Kumar Harsh** | Presentation Preparation, Project Documentation, Testing, Review, and Quality Assurance |
| **Lajami Sinha** | Project Testing, Quality Assurance(QA), Debugging Assistance, UI Review, Screenshot Collection, Repository Review |

---

## 🔮 Future Enhancements

- 3D electromagnetic wave visualization
- Wave polarization modes
- Wave interference simulation
- Adjustable wavelength and phase shift
- Maxwell's Equation visualization
- Export simulation as GIF or video
- Sound wave and light wave comparison module

---

## 📚 References

- NCERT Physics Class XII
- Maxwell's Electromagnetic Wave Theory
- Oracle Java Swing Documentation

---

## 📜 License

This project was developed for educational purposes as part of a Physics course.

---

## 👨‍💻 Developed By

**Krishna Tiwari**

Bachelor of Technology (Computer Science & Engineering)

⭐ If you found this project interesting, consider giving the repository a star.
