package com.fooddelivery.itemservice;

public class App {
    public static void main(String[] args) {
        // إنشاء كائن من ItemService
        ItemService service = new ItemService();

        // طباعة كل العناصر
        System.out.println("📋 قائمة الطعام:");
        for (Item item : service.getAllItems()) {
            System.out.println("🔹 " + item.getId() + " - " + item.getName() + " - " + item.getPrice() + " شيكل");
        }

        // تجربة جلب عنصر باستخدام ID
        System.out.println("\n🔍 البحث عن عنصر بالمعرف 2:");
        Item foundItem = service.getItemById(2L);
        if (foundItem != null) {
            System.out.println("✅ تم العثور على: " + foundItem.getName() + " بسعر " + foundItem.getPrice() + " شيكل");
        } else {
            System.out.println("❌ العنصر غير موجود");
        }
    }
}
