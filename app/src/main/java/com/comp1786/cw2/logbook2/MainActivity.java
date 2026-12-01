package com.comp1786.cw2.logbook2;

import android.app.*;
import android.os.Bundle;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.*;
import java.time.LocalDate;
import java.util.Locale;

public class MainActivity extends Activity {
    private LinearLayout page;
    private EditText name, date, location, organiser;
    private Spinner type;
    private TextView error;
    private boolean adding;

    private int dp(int n) {
        return Math.round(n * getResources().getDisplayMetrics().density);
    }
    private TextView text(String value, int size, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value); view.setTextSize(size); view.setTextColor(0xFF183248);
        view.setPadding(0, dp(5), 0, dp(5));
        if (bold) view.setTypeface(null, Typeface.BOLD);
        return view;
    }
    private void screen(String title) {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true); scroll.setBackgroundColor(0xFFF3F6FA);
        page = new LinearLayout(this); page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(24), dp(16), dp(24), dp(24));
        scroll.addView(page); setContentView(scroll);
        page.setOnApplyWindowInsetsListener((view, insets) -> {
            view.setPadding(dp(24), dp(16) + insets.getSystemWindowInsetTop(),
                    dp(24), dp(24) + insets.getSystemWindowInsetBottom());
            return insets;
        });
        page.addView(text(getString(R.string.app_name), 13, true));
        page.addView(text(title, 30, true));
    }
    private void button(int title, int id, Runnable action) {
        Button button = new Button(this); button.setText(title); button.setId(id);
        button.setOnClickListener(view -> action.run());
        page.addView(button, new LinearLayout.LayoutParams(-1, dp(52)));
    }
    private LinearLayout card() {
        LinearLayout card = new LinearLayout(this); card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(18), dp(14), dp(18), dp(14));
        GradientDrawable bg = new GradientDrawable(); bg.setColor(0xFFFFFFFF);
        bg.setCornerRadius(dp(16)); card.setBackground(bg);
        LinearLayout.LayoutParams layout = new LinearLayout.LayoutParams(-1, -2);
        layout.topMargin = dp(14); page.addView(card, layout); return card;
    }
    @Override public void onCreate(Bundle saved) {
        super.onCreate(saved);
        if (saved != null && saved.getBoolean("adding")) showForm(); else showList();
    }
    private void showList() {
        adding = false; screen(getString(R.string.title));
        page.addView(text(getString(R.string.memory_note), 14, false));
        button(R.string.add, R.id.add, this::showForm);
        page.addView(text("Events: " + MemoryStore.all().size(), 16, true));
        if (MemoryStore.all().isEmpty()) {
            LinearLayout empty = card();
            empty.addView(text(getString(R.string.empty), 22, true));
            empty.addView(text(getString(R.string.empty_hint), 15, false));
        }
        for (Event event : MemoryStore.all()) {
            LinearLayout row = card(); row.addView(text(event.name, 22, true));
            row.addView(text("Date: " + event.date, 16, false));
            row.addView(text("Location: " + event.location, 16, false));
            row.addView(text("Organiser: " + event.organiser, 16, false));
            row.addView(text("Type: " + event.type, 16, true));
        }
    }
    private EditText field(String label, String hint, int id) {
        TextView title = text(label, 16, true); page.addView(title);
        EditText input = new EditText(this); input.setId(id); input.setContentDescription(label);
        input.setHint(hint); input.setSingleLine(true); input.setTextSize(17);
        input.setFilters(new android.text.InputFilter[]{new android.text.InputFilter.LengthFilter(120)});
        title.setLabelFor(id); page.addView(input, new LinearLayout.LayoutParams(-1, dp(52)));
        return input;
    }
    private void showForm() {
        adding = true; screen(getString(R.string.add));
        page.addView(text(getString(R.string.form_hint), 14, false));
        name = field("Event name", "e.g. Campus workshop", R.id.name);
        date = field("Event date", "DD/MM/YYYY", R.id.date);
        date.setInputType(android.text.InputType.TYPE_CLASS_DATETIME
                | android.text.InputType.TYPE_DATETIME_VARIATION_DATE);
        Button choose = new Button(this); choose.setText(R.string.pick_date);
        choose.setOnClickListener(view -> {
            LocalDate initial = LocalDate.now();
            DatePickerDialog dialog = new DatePickerDialog(this,
                    (picker, year, month, day) -> date.setText(String.format(
                            Locale.UK, "%02d/%02d/%04d", day, month + 1, year)),
                    initial.getYear(), initial.getMonthValue() - 1, initial.getDayOfMonth());
            dialog.getDatePicker().setMinDate(new java.util.GregorianCalendar(1900, 0, 1).getTimeInMillis());
            dialog.getDatePicker().setMaxDate(new java.util.GregorianCalendar(2100, 11, 31).getTimeInMillis());
            dialog.show();
        });
        page.addView(choose);
        location = field("Event location", "e.g. Room 201", R.id.location);
        organiser = field("Event organiser", "e.g. Computing society", R.id.organiser);
        page.addView(text("Event type", 16, true));
        type = new Spinner(this); type.setId(R.id.type); type.setContentDescription("Event type");
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.event_types, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        type.setAdapter(adapter); page.addView(type, new LinearLayout.LayoutParams(-1, dp(52)));
        error = text("", 14, true); error.setId(R.id.error); error.setTextColor(0xFF9A2438);
        error.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE); page.addView(error);
        button(R.string.save, R.id.save, this::save);
        button(R.string.cancel, R.id.cancel, this::showList);
    }
    private boolean valid(EditText field, String message) {
        field.setError(message);
        return message == null;
    }

    private void save() {
        String eventName = name.getText().toString();
        String eventDate = date.getText().toString();
        String eventLocation = location.getText().toString();
        String eventOrganiser = organiser.getText().toString();
        String eventType = type.getSelectedItem().toString();
        boolean validInput = true;

        if (!valid(name, EventRules.required(eventName, "Event name"))) {
            validInput = false;
        }
        if (!valid(date, EventRules.dateError(eventDate))) {
            validInput = false;
        }
        if (!valid(location, EventRules.required(eventLocation, "Location"))) {
            validInput = false;
        }
        if (!valid(organiser, EventRules.required(eventOrganiser, "Organiser"))) {
            validInput = false;
        }

        String typeError = EventRules.typeError(eventType);
        if (typeError != null) {
            validInput = false;
        }

        InputMethodManager keyboard = (InputMethodManager)
                getSystemService(Context.INPUT_METHOD_SERVICE);
        keyboard.hideSoftInputFromWindow(name.getWindowToken(), 0);

        if (!validInput) {
            if (typeError != null) {
                error.setText(typeError);
            } else {
                error.setText(R.string.invalid);
            }
            return;
        }

        Event event = new Event(eventName, eventDate, eventLocation,
                eventOrganiser, eventType);
        MemoryStore.add(event);
        showList();
    }
    @Override public void onSaveInstanceState(Bundle saved) {
        saved.putBoolean("adding", adding); super.onSaveInstanceState(saved);
    }
    @Override public void onBackPressed() {
        if (adding) showList(); else super.onBackPressed();
    }
}
