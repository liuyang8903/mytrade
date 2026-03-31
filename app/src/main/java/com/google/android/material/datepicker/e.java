package com.google.android.material.datepicker;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.gb2;
import defpackage.y03;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class e extends y03 {
    private final TextInputLayout m;
    private final String n;
    private final DateFormat o;
    private final CalendarConstraints p;
    private final String q;
    private final Runnable r;
    private Runnable s;
    private int t = 0;

    e(final String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.n = str;
        this.o = dateFormat;
        this.m = textInputLayout;
        this.p = calendarConstraints;
        this.q = textInputLayout.getContext().getString(gb2.K);
        this.r = new Runnable() { // from class: com.google.android.material.datepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                e.b(e.this, str);
            }
        };
    }

    public static /* synthetic */ void a(e eVar, long j) {
        eVar.getClass();
        eVar.m.setError(String.format(eVar.q, eVar.g(f.c(j))));
        eVar.d();
    }

    public static /* synthetic */ void b(e eVar, String str) {
        TextInputLayout textInputLayout = eVar.m;
        DateFormat dateFormat = eVar.o;
        Context context = textInputLayout.getContext();
        textInputLayout.setError(context.getString(gb2.E) + "\n" + String.format(context.getString(gb2.G), eVar.g(str)) + "\n" + String.format(context.getString(gb2.F), eVar.g(dateFormat.format(new Date(p.p().getTimeInMillis())))));
        eVar.d();
    }

    private Runnable c(final long j) {
        return new Runnable() { // from class: com.google.android.material.datepicker.d
            @Override // java.lang.Runnable
            public final void run() {
                e.a(e.this, j);
            }
        };
    }

    private String g(String str) {
        return str.replace(' ', (char) 160);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (!Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage()) && editable.length() != 0 && editable.length() < this.n.length() && editable.length() >= this.t) {
            char charAt = this.n.charAt(editable.length());
            if (Character.isLetterOrDigit(charAt)) {
                return;
            }
            editable.append(charAt);
        }
    }

    @Override // defpackage.y03, android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.t = charSequence.length();
    }

    abstract void d();

    abstract void e(Long l);

    public void f(View view, Runnable runnable) {
        view.post(runnable);
    }

    @Override // defpackage.y03, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.m.removeCallbacks(this.r);
        this.m.removeCallbacks(this.s);
        this.m.setError(null);
        e(null);
        if (TextUtils.isEmpty(charSequence) || charSequence.length() < this.n.length()) {
            return;
        }
        try {
            Date parse = this.o.parse(charSequence.toString());
            this.m.setError(null);
            long time = parse.getTime();
            if (this.p.g().T(time) && this.p.n(time)) {
                e(Long.valueOf(parse.getTime()));
                return;
            }
            Runnable c = c(time);
            this.s = c;
            f(this.m, c);
        } catch (ParseException unused) {
            f(this.m, this.r);
        }
    }
}
