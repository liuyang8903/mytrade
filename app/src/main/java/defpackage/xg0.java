package defpackage;

import android.R;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class xg0 {
    public static void a(Window window, boolean z, Integer num, Integer num2) {
        boolean z2 = num == null || num.intValue() == 0;
        boolean z3 = num2 == null || num2.intValue() == 0;
        if (z2 || z3) {
            int b = gd1.b(window.getContext(), R.attr.colorBackground, -16777216);
            if (z2) {
                num = Integer.valueOf(b);
            }
            if (z3) {
                num2 = Integer.valueOf(b);
            }
        }
        f03.b(window, !z);
        int c = c(window.getContext(), z);
        int b2 = b(window.getContext(), z);
        window.setStatusBarColor(c);
        window.setNavigationBarColor(b2);
        f(window, d(c, gd1.i(num.intValue())));
        e(window, d(b2, gd1.i(num2.intValue())));
    }

    private static int b(Context context, boolean z) {
        if (z && Build.VERSION.SDK_INT < 27) {
            return z10.k(gd1.b(context, R.attr.navigationBarColor, -16777216), ChatMessage.IS_IMAGE);
        }
        if (z) {
            return 0;
        }
        return gd1.b(context, R.attr.navigationBarColor, -16777216);
    }

    private static int c(Context context, boolean z) {
        if (z && Build.VERSION.SDK_INT < 23) {
            return z10.k(gd1.b(context, R.attr.statusBarColor, -16777216), ChatMessage.IS_IMAGE);
        }
        if (z) {
            return 0;
        }
        return gd1.b(context, R.attr.statusBarColor, -16777216);
    }

    private static boolean d(int i, boolean z) {
        if (gd1.i(i)) {
            return true;
        }
        return i == 0 && z;
    }

    public static void e(Window window, boolean z) {
        f03.a(window, window.getDecorView()).c(z);
    }

    public static void f(Window window, boolean z) {
        f03.a(window, window.getDecorView()).d(z);
    }
}
