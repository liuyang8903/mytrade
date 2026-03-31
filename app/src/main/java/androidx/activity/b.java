package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.i;
import androidx.lifecycle.l;
import defpackage.ob1;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class b implements l {
    private static int n;
    private static Field o;
    private static Field p;
    private static Field q;
    private Activity m;

    b(Activity activity) {
        this.m = activity;
    }

    private static void a() {
        try {
            n = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            p = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            q = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            o = declaredField3;
            declaredField3.setAccessible(true);
            n = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.lifecycle.l
    public void b(ob1 ob1Var, i.a aVar) {
        if (aVar != i.a.ON_DESTROY) {
            return;
        }
        if (n == 0) {
            a();
        }
        if (n == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.m.getSystemService("input_method");
            try {
                Object obj = o.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            try {
                                View view = (View) p.get(inputMethodManager);
                                if (view == null) {
                                    return;
                                }
                                if (view.isAttachedToWindow()) {
                                    return;
                                }
                                try {
                                    q.set(inputMethodManager, null);
                                    inputMethodManager.isActive();
                                } catch (IllegalAccessException unused) {
                                }
                            } catch (IllegalAccessException unused2) {
                            }
                        } catch (ClassCastException unused3) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (IllegalAccessException unused4) {
            }
        }
    }
}
