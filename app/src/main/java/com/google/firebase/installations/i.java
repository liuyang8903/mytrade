package com.google.firebase.installations;

import android.text.TextUtils;
import defpackage.kl2;
import defpackage.r00;
import defpackage.zt1;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class i {
    public static final long b = TimeUnit.HOURS.toSeconds(1);
    private static final Pattern c = Pattern.compile("\\AA[\\w-]{38}\\z");
    private static i d;
    private final r00 a;

    private i(r00 r00Var) {
        this.a = r00Var;
    }

    public static i c() {
        return d(kl2.b());
    }

    public static i d(r00 r00Var) {
        if (d == null) {
            d = new i(r00Var);
        }
        return d;
    }

    static boolean g(String str) {
        return c.matcher(str).matches();
    }

    static boolean h(String str) {
        return str.contains(":");
    }

    public long a() {
        return this.a.a();
    }

    public long b() {
        return TimeUnit.MILLISECONDS.toSeconds(a());
    }

    public long e() {
        return (long) (Math.random() * 1000.0d);
    }

    public boolean f(zt1 zt1Var) {
        return TextUtils.isEmpty(zt1Var.b()) || zt1Var.h() + zt1Var.c() < b() + b;
    }
}
