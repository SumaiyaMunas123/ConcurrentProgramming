//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        SharedFile sharedFile = new SharedFile();

        for (int i = 1; i < 3; i++) {
            Thread reader = new Thread(() -> {
                for (int j = 0; j < 4; j++) {
                    try {
                        sharedFile.read();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }, "Reader");

            reader.start();
        }


        for (int i = 0; i < 3; i++) {


            Thread writer = new Thread(() -> {
                for (int j = 0; j < 4; j++) {
                    try {
                        sharedFile.write("New Content" + j);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                }
            }, "Writer");
            writer.start();

        }


    }
}