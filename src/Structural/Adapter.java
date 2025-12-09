package Structural;

public class Adapter {

    //Adapter = Bộ chuyển đổi: giống như là Người Việt nói "Xin chào" → [Adapter] → Người Anh nghe "Hello"

    // 1. Target: Người nói tiếng Anh
    interface EnglishSpeaker {
        void speakEnglish(String message);
    }

    // 2. Adaptee: Người nói tiếng Việt
    static class VietnameseSpeaker {
        public void speakVietnamese(String message) {
            System.out.println("🇻🇳 Nói tiếng Việt: " + message);
        }
    }

    // 3. Adapter: Phiên dịch viên
    static class TranslatorAdapter implements EnglishSpeaker {
        private VietnameseSpeaker vietnameseSpeaker;

        public TranslatorAdapter(VietnameseSpeaker speaker) {
            this.vietnameseSpeaker = speaker;
        }

        @Override
        public void speakEnglish(String englishMessage) {
            // Dịch tiếng Anh → tiếng Việt
            String vietnameseMessage = translateToVietnamese(englishMessage);
            vietnameseSpeaker.speakVietnamese(vietnameseMessage);
        }

        private String translateToVietnamese(String english) {
            // Dịch đơn giản
            if (english.equals("Hello")) return "Xin chào";
            if (english.equals("Thank you")) return "Cảm ơn";
            if (english.equals("Goodbye")) return "Tạm biệt";
            return "[Đã dịch: " + english + "]";
        }
    }


    public static void main(String[] args) {
        System.out.println("=== DEMO ADAPTER PATTERN ===\n");


        System.out.println(". ADAPTER PHIÊN DỊCH:");
        VietnameseSpeaker vietnamese = new VietnameseSpeaker();
        EnglishSpeaker translator = new TranslatorAdapter(vietnamese);
        translator.speakEnglish("Hello");
        translator.speakEnglish("Thank you");


    }


}
