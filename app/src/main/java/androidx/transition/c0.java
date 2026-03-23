package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class c0 {
    private static final d0 a;
    static final Property b;
    static final Property c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(c0.b(view));
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f) {
            c0.f(view, f.floatValue());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends Property {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return view.getClipBounds();
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new h0();
        } else if (i >= 23) {
            a = new g0();
        } else if (i >= 22) {
            a = new f0();
        } else {
            a = new e0();
        }
        b = new a(Float.class, "translationAlpha");
        c = new b(Rect.class, "clipBounds");
    }

    static void a(View view) {
        a.a(view);
    }

    static float b(View view) {
        return a.c(view);
    }

    static void c(View view) {
        a.d(view);
    }

    static void d(View view, Matrix matrix) {
        a.e(view, matrix);
    }

    static void e(View view, int i, int i2, int i3, int i4) {
        a.f(view, i, i2, i3, i4);
    }

    static void f(View view, float f) {
        a.g(view, f);
    }

    static void g(View view, int i) {
        a.h(view, i);
    }

    static void h(View view, Matrix matrix) {
        a.i(view, matrix);
    }

    static void i(View view, Matrix matrix) {
        a.j(view, matrix);
    }
}
