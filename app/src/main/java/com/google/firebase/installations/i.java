package com.google.firebase.installations;

import android.text.TextUtils;
import defpackage.f22;
import defpackage.k10;
import defpackage.mx2;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class i {
    public static final long b = TimeUnit.HOURS.toSeconds(1);
    private static final Pattern c = Pattern.compile("\\AA[\\w-]{38}\\z");
    private static i d;
    private final k10 a;

    private i(k10 k10Var) {
        this.a = k10Var;
    }

    public static i c() {
        return d(mx2.b());
    }

    public static i d(k10 k10Var) {
        if (d == null) {
            d = new i(k10Var);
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

    public boolean f(f22 f22Var) {
        return TextUtils.isEmpty(f22Var.b()) || f22Var.h() + f22Var.c() < b() + b;
    }
}
