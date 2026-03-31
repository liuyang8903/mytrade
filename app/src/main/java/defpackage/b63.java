package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import defpackage.xs0;
import defpackage.ys0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class b63 extends h63 {
    private static Class b = null;
    private static Constructor c = null;
    private static Method d = null;
    private static Method e = null;
    private static boolean f = false;

    b63() {
    }

    private static boolean i(Object obj, String str, int i, boolean z) {
        l();
        try {
        } catch (IllegalAccessException | InvocationTargetException e2) {
            e = e2;
        }
        try {
            return ((Boolean) d.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (InvocationTargetException e3) {
            e = e3;
            throw new RuntimeException(e);
        }
    }

    private static Typeface j(Object obj) {
        Object newInstance;
        l();
        try {
            newInstance = Array.newInstance((Class<?>) b, 1);
            Array.set(newInstance, 0, obj);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            e = e2;
        }
        try {
            return (Typeface) e.invoke(null, newInstance);
        } catch (InvocationTargetException e3) {
            e = e3;
            throw new RuntimeException(e);
        }
    }

    private File k(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String readlink = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(readlink).st_mode)) {
                return new File(readlink);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }

    private static void l() {
        Method method;
        Class<?> cls;
        Method method2;
        if (f) {
            return;
        }
        f = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e("TypefaceCompatApi21Impl", e2.getClass().getName(), e2);
            method = null;
            cls = null;
            method2 = null;
        }
        c = constructor;
        b = cls;
        d = method2;
        e = method;
    }

    private static Object m() {
        l();
        try {
            return c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // defpackage.h63
    public Typeface a(Context context, xs0.c cVar, Resources resources, int i) {
        Object m = m();
        for (xs0.d dVar : cVar.a()) {
            File e2 = i63.e(context);
            if (e2 == null) {
                return null;
            }
            try {
                if (!i63.c(e2, resources, dVar.b())) {
                    return null;
                }
                if (!i(m, e2.getPath(), dVar.e(), dVar.f())) {
                    return null;
                }
                e2.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                e2.delete();
            }
        }
        return j(m);
    }

    @Override // defpackage.h63
    public Typeface b(Context context, CancellationSignal cancellationSignal, ys0.b[] bVarArr, int i) {
        FileInputStream fileInputStream;
        Typeface d2;
        if (bVarArr.length < 1) {
            return null;
        }
        ys0.b h = h(bVarArr, i);
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(h.e(), "r", cancellationSignal);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            try {
                File k = k(openFileDescriptor);
                try {
                    if (k != null && k.canRead()) {
                        d2 = Typeface.createFromFile(k);
                        openFileDescriptor.close();
                        return d2;
                    }
                    d2 = super.d(context, fileInputStream);
                    fileInputStream.close();
                    openFileDescriptor.close();
                    return d2;
                } finally {
                }
                fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
