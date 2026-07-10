package com.example.kstylenest;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;

public class AddressManager {
    private static final String PREF_NAME = "address_prefs";
    private static final String KEY_DEFAULT_NAME = "default_name";
    private static final String KEY_DEFAULT_STREET = "default_street";
    private static final String KEY_DEFAULT_CITY = "default_city";
    private static final String KEY_DEFAULT_PHONE = "default_phone";
    private static final String KEY_HAS_DEFAULT = "has_default";

    private static AddressManager instance;
    private final List<Address> addresses;
    private final SharedPreferences pref;

    private AddressManager(Context context) {
        pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        addresses = new ArrayList<>();
        loadSavedAddresses();
    }

    public static synchronized AddressManager getInstance(Context context) {
        if (instance == null) {
            instance = new AddressManager(context.getApplicationContext());
        }
        return instance;
    }

    private void loadSavedAddresses() {
        addresses.clear();
        if (pref.getBoolean(KEY_HAS_DEFAULT, false)) {
            addresses.add(new Address(
                "default",
                "Home",
                pref.getString(KEY_DEFAULT_NAME, ""),
                pref.getString(KEY_DEFAULT_PHONE, ""),
                pref.getString(KEY_DEFAULT_STREET, ""),
                pref.getString(KEY_DEFAULT_CITY, ""),
                true
            ));
        } else {
            // Initial sample if nothing saved
            addresses.add(new Address("1", "Home", "Jane Doe", "+1 234 567 890", "123 Fashion Ave", "Style City, NY 10001", true));
        }
    }

    public List<Address> getAddresses() {
        return new ArrayList<>(addresses);
    }

    public Address getDefaultAddress() {
        for (Address a : addresses) {
            if (a.isDefault()) return a;
        }
        return null;
    }

    public void addAddress(Address address) {
        if (address.isDefault()) {
            clearDefaults();
            saveDefaultToPrefs(address);
        }
        // For simplicity in this demo, we're mostly managing the primary default address
        addresses.add(address);
    }

    private void saveDefaultToPrefs(Address address) {
        SharedPreferences.Editor editor = pref.edit();
        editor.putBoolean(KEY_HAS_DEFAULT, true);
        editor.putString(KEY_DEFAULT_NAME, address.getFullName());
        editor.putString(KEY_DEFAULT_STREET, address.getStreet());
        editor.putString(KEY_DEFAULT_CITY, address.getCity());
        editor.putString(KEY_DEFAULT_PHONE, address.getPhone());
        editor.apply();
    }

    private void clearDefaults() {
        for (Address a : addresses) {
            a.setDefault(false);
        }
        pref.edit().putBoolean(KEY_HAS_DEFAULT, false).apply();
    }

    public void removeAddress(String id) {
        addresses.removeIf(a -> a.getId().equals(id));
        if (!hasDefaultInList()) {
            pref.edit().putBoolean(KEY_HAS_DEFAULT, false).apply();
        }
    }
    
    private boolean hasDefaultInList() {
        for (Address a : addresses) {
            if (a.isDefault()) return true;
        }
        return false;
    }
}
