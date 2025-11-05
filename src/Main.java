import java.util.Scanner;
import java.util.ArrayList;

public class Main
{
    public static void main(String[] args)
    {
        ArrayList<String> menu = new ArrayList<>();
        boolean finished = false;
        Scanner in = new Scanner(System.in);
        String menuChoice = "";

        do {
            menuChoice = displayMenu(in, menu);
            switch (menuChoice.toUpperCase())
            {
                case "P":
                    displayList(menu);
                    break;
                case "I":
                    insertItem(in, menu);
                    break;
                case "D":
                    deleteItem(in, menu);
                    break;
                case "A":
                    addItem(in, menu);
                    break;
                case "Q":
                    if (SafeInput.getYNConfirm(in, "Are you finished?"))
                    {
                        finished = true;
                    }
                    break;
            }
        } while (!finished);
    }


    public static void addItem(Scanner in, ArrayList menu)
    {
        String itemAdd = SafeInput.getNonZeroLenString(in, "Type the item you wish to insert.");
        menu.add(itemAdd);
    }

    public static void deleteItem(Scanner in, ArrayList menu)
    {
        int itemDelete = SafeInput.getRangedInt(in, "Type the number of the item you want to remove.", 1, menu.size());
        menu.remove(itemDelete - 1);
    }

    public static void displayList(ArrayList menu)
    {
        for (int i = 0; i < menu.size(); i++)
        {
            System.out.println(menu.get(i));
        }
    }

    private static String displayMenu(Scanner in, ArrayList menu)
    {
        if (menu.isEmpty())
        {
            System.out.println("Empty! You must add an item.");
        }
        else
        {
            System.out.println("Your Current List:");
            for (int i = 0; i < menu.size(); i++)
            {
                System.out.printf("    %d. %s\n", i + 1 , menu.get(i));
            }
        }
        return SafeInput.getRegExString(in, "Make your choice:\n    A: Add\n    D: Delete\n    I: Insert\n    P: Print\n    Q: Quit\n    Choice", "[AaDdIiPpQq]").toUpperCase();
    }

    private static void insertItem(Scanner in, ArrayList menu)
    {
        if (menu.isEmpty())
        {
            System.out.println("Empty! Lets add an item");
            addItem(in, menu);
            return;
        }
        printNumberedList(menu);
        int index = SafeInput.getRangedInt(in, "Enter the position to insert the item:", 1, menu.size() + 1);
        String item = SafeInput.getNonZeroLenString(in, "Enter the item you want to insert:");
        menu.add(index - 1, item);
        System.out.println("Item inserted at position: " + index);
    }
    private static void printNumberedList(ArrayList menu)
    {
        if (menu.isEmpty()) {
            System.out.println("The list is currently empty.");
            return;
        }
        System.out.println("Numbered List:");
        for (int i = 0; i < menu.size(); i++) {
            System.out.println((i + 1) + ": " + menu.get(i));
        }
    }
}