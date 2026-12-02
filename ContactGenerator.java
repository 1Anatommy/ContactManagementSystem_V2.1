import java.util.HashSet;
import java.util.Random;

// Creates random contacts for testing the list and the search algorithms
public class ContactGenerator {

    public static final int MAX = 100000;

    private static final String[] FIRST_NAMES = {
            "Anna", "Bea", "Carlo", "Diana", "Ethan", "Faith", "Gabriel", "Hannah",
            "Ivan", "Julia", "Kevin", "Liza", "Marco", "Nina", "Oscar", "Paula",
            "Rafael", "Sofia", "Tomas", "Vera"
    };

    private static final String[] LAST_NAMES = {
            "Reyes", "Garcia", "Mendoza", "Lopez", "Cruz", "Ramos", "Santos", "Torres",
            "Flores", "Rivera", "Gonzales", "Bautista", "Villanueva", "Castillo",
            "Aquino", "Navarro", "Domingo", "Salazar", "Mercado", "Pascual"
    };

    private static final Random random = new Random();

    // Adds "count" contacts to the end of the list, with IDs starting at firstId
    public static void generate(ContactList list, int firstId, int count) {

        // Remember used phone numbers so there are no duplicates
        HashSet<Long> usedPhones = new HashSet<>();
        for (int i = 0; i < list.getSize(); i++) {
            usedPhones.add(list.get(i).getPhone());
        }

        for (int i = 0; i < count; i++) {
            String first = pick(FIRST_NAMES);
            String last  = pick(LAST_NAMES);

            TelecoProvider provider = TelecoProvider.ALL[random.nextInt(TelecoProvider.ALL.length)];

            long phone = randomPhone(provider);
            while (!usedPhones.add(phone)) {
                phone = randomPhone(provider);
            }

            // At most 26 characters, which is the Validator limit
            String email = first.toLowerCase() + random.nextInt(1000) + "@mail.com";

            list.insertAtEnd(new Contact(firstId + i, first + " " + last, phone, email, provider));
        }
    }

    // A phone number whose prefix really belongs to the provider
    private static long randomPhone(TelecoProvider provider) {
        int prefix = provider.getPrefix(random.nextInt(provider.getPrefixCount()));

        // Skip prefixes that detect() would assign to another provider
        while (TelecoProvider.detect(prefix) != provider) {
            prefix = provider.getPrefix(random.nextInt(provider.getPrefixCount()));
        }
        return prefix * 10000000L + random.nextInt(10000000);
    }

    private static String pick(String[] values) {
        return values[random.nextInt(values.length)];
    }
}
