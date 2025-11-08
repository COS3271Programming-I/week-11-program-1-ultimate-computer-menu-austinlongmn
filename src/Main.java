import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Main {

  // Static variables
  static Scanner scanner = new Scanner(System.in);
  static Map<String, Runnable> apps = getApps();

  // App skeletons
  static void display() {
    System.out.println("display");
  }

  static void textArt() {
    System.out.println("textArt");
  }

  static void calculator() {
    System.out.println("calculator");
  }

  static void binaryCalculator() {
    System.out.println("binaryCalculator");
  }

  static void encouragement() {
    System.out.println("encouragement");
  }

  static void dice() {
    System.out.println("dice");
  }

  static void oppish() {
    System.out.println("oppish");
  }

  static void fibonacci() {
    System.out.println("fibonacci");
  }

  static void doubleFactorial() {
    System.out.println("doubleFactorial");
  }

  // Mainline
  public static void main(String[] args) {
    int largestWidth = getWidestAppName();
    int columns = 3;

    clearScreen();
    System.out.println("Welcome to the ULTIMATE COMPUTER.");

    String userInput;

    // User input loop
    while (true) {
      System.out.println("Apps:");
      printApps(largestWidth, columns);

      System.out.println("Enter your choice or \"Quit\" to quit.");
      System.out.println();

      System.out.print("> ");
      userInput = scanner.nextLine();

      if (userInput.matches("[Qq]uit|[Ee]xit")) {
        break;
      }

      // Sanitize user input and get method that needs to be run
      Runnable function = apps.get(
        userInput
          .toUpperCase()
          .replaceAll("APP", "")
          .replaceAll("\\s+", " ")
          .strip()
      );

      clearScreen();

      if (function != null) {
        function.run();
        waitForUser();
      } else {
        System.err.println("Error: you must specify a valid app.");
        System.out.println("The available apps are as follows:");
        printApps(largestWidth, columns);

        waitForUser();
      }

      clearScreen();
    }
  }

  static void printApps(int widest, int columns) {
    int counter = 0;
    for (String value : apps.keySet()) {
      counter++;
      System.out.print(value + " ".repeat((widest - value.length()) + 1));
      if (counter % columns == 0) {
        System.out.println();
      }
    }
  }

  // Prompt the user to enter so that the screen doesn't get cleared before they
  // can see the output
  static void waitForUser() {
    System.out.print("Press enter to continue. ");
    scanner.nextLine();
  }

  // Calculate width of each column in `printApps`
  static int getWidestAppName() {
    int widest = 0;
    for (String value : apps.keySet()) {
      int len = value.length();
      if (len > widest) {
        widest = len;
      }
    }

    return widest;
  }

  // Get a mapping from the name of the app to the actual method.
  static Map<String, Runnable> getApps() {
    Map<String, Runnable> apps = new HashMap<>();
    apps.put("DISPLAY", Main::display);
    apps.put("TEXT ART", Main::textArt);
    apps.put("CALCULATOR", Main::calculator);
    apps.put("BINARY CALCULATOR", Main::binaryCalculator);
    apps.put("ENCOURAGEMENT", Main::encouragement);
    apps.put("DICE", Main::dice);
    apps.put("OPPISH", Main::oppish);
    apps.put("FIBONACCI", Main::fibonacci);
    apps.put("DOUBLE FACTORIAL", Main::doubleFactorial);

    return apps;
  }

  // https://stackoverflow.com/questions/2979383/how-to-clear-the-console-using-java
  public static void clearScreen() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
  }
}
