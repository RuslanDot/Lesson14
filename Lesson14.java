package homework;
public class Lesson14 {

    interface Printer {
        void print(ConsolePrinter.Message message);
    }

    static class ConsolePrinter implements Printer {

        public static class Message {
            private String text;
            private String sender;

            public Message(String text, String sender) {
                this.text = text;
                this.sender = sender;
            }

            public String getText() {
                return text;
            }

            public void setText(String text) {
                this.text = text;
            }

            public String getSender() {
                return sender;
            }

            public void setSender(String sender) {
                this.sender = sender;
            }
        }

        @Override
        public void print(Message message) {

            if (message.getText() == null && message.getSender() == null) {

                Printer anonymousPrinter = new Printer() {
                    @Override
                    public void print(Message msg) {
                        System.out.println(
                                "Опрацьовується пусте повідомлення від анонімного користувача..."
                        );
                    }
                };

                anonymousPrinter.print(message);
                return;
            }

            if (message.getSender() == null || message.getSender().isEmpty()) {
                System.out.println(
                        "Анонімний користувач відправив повідомлення: " + message.getText()
                );
            } else {
                System.out.println(
                        "Користувач " + message.getSender()
                                + " відправив повідомлення: " + message.getText()
                );
            }
        }
    }

    public static void main(String[] args) {

        Printer printer = new ConsolePrinter();

        ConsolePrinter.Message msg1 =
                new ConsolePrinter.Message("Привіт!", "Іван");

        ConsolePrinter.Message msg2 =
                new ConsolePrinter.Message("Добрий день", null);

        ConsolePrinter.Message msg3 =
                new ConsolePrinter.Message(null, null);

        printer.print(msg1);
        printer.print(msg2);
        printer.print(msg3);
    }


}