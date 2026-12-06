# THE DELI

## How To Use

1. Clone the repository and open it in IntelliJ
2. Run Main.java
3. enter 1 listed in the menu, to make new order, or 0 to end the program early
4. After you confirmed and entered 1, it will prompt you on "what is your order?"
5. after you're done filling your order and checkout, and if you confirm in check out that you want to save your receipt go to the 
[receipts](receipts) file, it should end up there.

## Diagrams
initial diagram
![top_lvl_diagram.png](images/top_lvl_diagram.png)

updated diagram
![Untitled-2026-11-17-0907.png](images/Untitled-2026-11-17-0907.png)

## Interesting Code

Method location:

package - [ui](src/main/java/com/pluralsight/ui), class - [UserInterface.java](src/main/java/com/pluralsight/ui/UserInterface.java), lines - 473 to 487
```java
    private static String inputToCorrectInput(String prompt, String[] correctAnswers) {
        boolean isCorrect = false;
        String input = "";

        while (!isCorrect) {
            System.out.print(prompt);
            input = scanner.nextLine().toLowerCase().trim();

            for (String correctAnswer : correctAnswers) {
                if (input.equals(correctAnswer)) {isCorrect = true; break;}
            }
            if (!isCorrect) {System.out.println("invalid command");}
        }
        return input;
    }
```

## ScreenShots

---
<img alt="Screenshot 2026-12-03 at 7.16.49 PM.png" height="350" src="Screenshot%202026-12-03%20at%207.16.49%E2%80%AFPM.png" width="300"/>

---
<img alt="Screenshot 2026-12-03 at 7.18.15 PM.png" height="350" src="Screenshot%202026-12-03%20at%207.18.15%E2%80%AFPM.png" width="300"/>

---
<img alt="Screenshot 2026-12-03 at 7.20.49 PM.png" height="350" src="Screenshot%202026-12-03%20at%207.20.49%E2%80%AFPM.png" width="300"/>
