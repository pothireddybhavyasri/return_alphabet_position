<p align="center">
  <img src="./public/readme/animated-hero.svg" alt="Alphabet Position Finder — Java Swing Gradient UI Converting Letters to 1–26 Alphabetical Positions." width="100%">
</p>

<p align="center">
  <img alt="Java" src="https://img.shields.io/badge/Java-Swing%20%2B%20Graphics2D-007BA7?style=flat-square&labelColor=050505&logo=openjdk&logoColor=F8FAFC">
  <img alt="UI" src="https://img.shields.io/badge/Theme-GradientPaint-FF2D75?style=flat-square&labelColor=050505">
  <img alt="Branch" src="https://img.shields.io/badge/Source-javacode%20branch-8B5CF6?style=flat-square&labelColor=050505">
</p>

<h3 align="center">A gradient-styled Java Swing application converting letters in any input text into their 1–26 alphabetical positions.</h3>

<p align="center">
  <a href="#-the-problem">The problem</a> ·
  <a href="#-the-solution">The solution</a> ·
  <a href="#-how-it-works">How it works</a> ·
  <a href="#-gradient-ui-letter-mapping">Gradient UI & Letter Mapping</a> ·
  <a href="#-workflow">Workflow</a> ·
  <a href="#-architecture">Architecture</a> ·
  <a href="#-local-setup--usage">Setup</a>
</p>

---

## ◆ The problem

Encoding exercises frequently map letters `A`–`Z` (or `a`–`z`) to their `1`–`26` ordinal positions, which is tedious to verify manually on longer strings.

Combining a quick character converter with custom Java2D gradients makes string-encoding practice engaging:

**How do custom `GradientPaint` surfaces and character-offset arithmetic combine in Java Swing?**

---

## ◆ The solution

Alphabet Position Finder (`AlphabetPositionGUI.java`) pairs a custom `Graphics2D` gradient panel with instant letter-to-position translation:

- Custom `JPanel` overriding `paintComponent` with `Graphics2D` and `GradientPaint`
- `Segoe UI` typography, bordered `JTextField` input, and teal/red styled `Convert` and `Clear` buttons
- Maps alphabetic characters (`a`–`z` / `A`–`Z`) into `1`–`26` positions inside `outputArea`
- One-click `Clear` button resetting both input and output fields

```text
Enter Text in JTextField
       ↓
Click Convert
       ↓
Iterate Characters (A–Z / a–z)
       ↓
Map to 1–26 Alphabet Position
       ↓
Render Result in Output Area
       ↺
```

Implemented in `AlphabetPositionGUI.java` on the `javacode` branch.

---

## ◆ How it works

<p align="center">
  <b>Enter Text → Click Convert → Normalize Case → Offset 'a' + 1 → Display</b>
</p>

<table>
<tr>
<td width="33%" valign="top">

**GradientPaint Canvas**

Draws a smooth vertical gradient backdrop using `Graphics2D` inside `paintComponent`.

</td>
<td width="33%" valign="top">

**Styled Controls**

Pairs `Segoe UI` fonts, crisp white borders, and color-coded `Convert` / `Clear` buttons.

</td>
<td width="33%" valign="top">

**Case-Insensitive Mapping**

Translates both uppercase and lowercase letters into `1`–`26` positions.

</td>
</tr>
<tr>
<td valign="top">

**Clean Reset**

Clears input and output areas in one click for quick repeated testing.

</td>
</tr>
</table>

---

## ◆ Gradient UI & Letter Mapping

`AlphabetPositionGUI` showcases custom Swing styling alongside character ASCII arithmetic:

- Centered `500x400` frame (`setLocationRelativeTo(null)`).
- Custom `GradientPaint` panel painting from `(255, 170, 170)` to `(120, 180, 255)`.

<table>
<tr>
<td width="50%" valign="top"><img src="./public/readme/feature-illustrations/gradient-ui.svg" alt="GradientPaint Swing Backdrop" width="100%"></td>
<td width="50%" valign="top"><img src="./public/readme/feature-illustrations/char-mapper.svg" alt="A–Z to 1–26 Mapper" width="100%"></td>
</tr>
</table>

---

## ◆ Workflow

<p align="center">
  <img src="./public/readme/workflow.svg" alt="Alphabet Position Finder Workflow" width="100%">
</p>

Custom `Graphics2D` styling pairs seamlessly with fast character arithmetic.

---

## ◆ Why Alphabet Position Finder

Polishing a simple character-mapping utility with `GradientPaint` and clean typography demonstrates attention to user experience even in small tools.

**Custom Java2D visuals. Fast character mapping. Clean Swing interaction.**

---

## ◆ Product

### Gradient Panel (`AlphabetPositionGUI`)

Renders the `Graphics2D` gradient background and styled buttons.

### Converter (`actionPerformed`)

Maps input characters to `1`–`26` positions and handles field clearing.

---

## ◆ Technology

| Layer | Technology |
| --- | --- |
| Language | Java (JDK) |
| UI & 2D Graphics | Java Swing + `Graphics2D` (`GradientPaint`) |
| Source Branch | `javacode` (`AlphabetPositionGUI.java`) |

---

## ◆ Architecture

<p align="center">
  <img src="./public/readme/architecture.svg" alt="Alphabet Position Finder System Architecture" width="100%">
</p>

- Source code (`AlphabetPositionGUI.java`) resides on the `javacode` branch.

---

## ◆ Local Setup & Usage

Checkout the `javacode` branch where `AlphabetPositionGUI.java` resides:

```bash
git clone https://github.com/pothireddybhavyasri/return_alphabet_position.git
cd return_alphabet_position
git checkout javacode
javac AlphabetPositionGUI.java
java AlphabetPositionGUI
```

---

## ◆ Source

[**https://github.com/pothireddybhavyasri/return_alphabet_position**](https://github.com/pothireddybhavyasri/return_alphabet_position)

---

## ◆ Built with purpose

> **Thoughtful styling and crisp visual feedback elevate even compact character-encoding tools.**

**Enter text. Compute positions. Enjoy clean Swing UI.**
