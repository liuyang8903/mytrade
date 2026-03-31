package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class f implements d {
    private static Class n;
    private static boolean o;
    private static Method p;
    private static boolean q;
    private static Method r;
    private static boolean s;
    private final View m;

    private f(View view) {
        this.m = view;
    }

    static d b(View view, ViewGroup viewGroup, Matrix matrix) {
        c();
        Method method = p;
        if (method != null) {
            try {
                return new f((View) method.invoke(null, view, viewGroup, matrix));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
        return null;
    }

    private static void c() {
        if (q) {
            return;
        }
        try {
            d();
            Method declaredMethod = n.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
            p = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e) {
            Log.i("GhostViewApi21", "Failed to retrieve addGhost method", e);
        }
        q = true;
    }

    private static void d() {
        if (o) {
            return;
        }
        try {
            n = Class.forName("android.view.GhostView");
        } catch (ClassNotFoundException e) {
            Log.i("GhostViewApi21", "Failed to retrieve GhostView class", e);
        }
        o = true;
    }

    private static void e() {
        if (s) {
            return;
        }
        try {
            d();
            Method declaredMethod = n.getDeclaredMethod("removeGhost", View.class);
            r = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e) {
            Log.i("GhostViewApi21", "Failed to retrieve removeGhost method", e);
        }
        s = true;
    }

    static void f(View view) {
        e();
        Method method = r;
        if (method != null) {
            try {
                method.invoke(null, view);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    @Override // androidx.transition.d
    public void setVisibility(int i) {
        this.m.setVisibility(i);
    }

    @Override // androidx.transition.d
    public void a(ViewGroup viewGroup, View view) {
    }
}
