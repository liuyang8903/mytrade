package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import defpackage.xs0;
import defpackage.ys0;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class c63 extends h63 {
    private static final Class b;
    private static final Constructor c;
    private static final Method d;
    private static final Method e;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi24Impl", e2.getClass().getName(), e2);
            cls = null;
            method = null;
            method2 = null;
        }
        c = constructor;
        b = cls;
        d = method2;
        e = method;
    }

    c63() {
    }

    private static boolean i(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) d.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private static Typeface j(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) b, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) e.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean k() {
        Method method = d;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    private static Object l() {
        try {
            return c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // defpackage.h63
    public Typeface a(Context context, xs0.c cVar, Resources resources, int i) {
        Object l = l();
        if (l == null) {
            return null;
        }
        for (xs0.d dVar : cVar.a()) {
            ByteBuffer b2 = i63.b(context, resources, dVar.b());
            if (b2 == null || !i(l, b2, dVar.c(), dVar.e(), dVar.f())) {
                return null;
            }
        }
        return j(l);
    }

    @Override // defpackage.h63
    public Typeface b(Context context, CancellationSignal cancellationSignal, ys0.b[] bVarArr, int i) {
        Object l = l();
        if (l == null) {
            return null;
        }
        br2 br2Var = new br2();
        for (ys0.b bVar : bVarArr) {
            Uri e2 = bVar.e();
            ByteBuffer byteBuffer = (ByteBuffer) br2Var.get(e2);
            if (byteBuffer == null) {
                byteBuffer = i63.f(context, cancellationSignal, e2);
                br2Var.put(e2, byteBuffer);
            }
            if (byteBuffer == null || !i(l, byteBuffer, bVar.d(), bVar.g(), bVar.h())) {
                return null;
            }
        }
        Typeface j = j(l);
        if (j == null) {
            return null;
        }
        return Typeface.create(j, i);
    }
}
