package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import defpackage.ap0;
import defpackage.bp0;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class zs2 {
    private ConcurrentHashMap a = new ConcurrentHashMap();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements b {
        a() {
        }

        @Override // zs2.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int a(bp0.b bVar) {
            return bVar.e();
        }

        @Override // zs2.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(bp0.b bVar) {
            return bVar.f();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private interface b {
        int a(Object obj);

        boolean b(Object obj);
    }

    zs2() {
    }

    private static Object e(Object[] objArr, int i, b bVar) {
        return f(objArr, (i & 1) == 0 ? 400 : 700, (i & 2) != 0, bVar);
    }

    private static Object f(Object[] objArr, int i, boolean z, b bVar) {
        Object obj = null;
        int i2 = Integer.MAX_VALUE;
        for (Object obj2 : objArr) {
            int abs = (Math.abs(bVar.a(obj2) - i) * 2) + (bVar.b(obj2) == z ? 0 : 1);
            if (obj == null || i2 > abs) {
                obj = obj2;
                i2 = abs;
            }
        }
        return obj;
    }

    public abstract Typeface a(Context context, ap0.c cVar, Resources resources, int i);

    public abstract Typeface b(Context context, CancellationSignal cancellationSignal, bp0.b[] bVarArr, int i);

    protected Typeface c(Context context, InputStream inputStream) {
        File e = at2.e(context);
        if (e == null) {
            return null;
        }
        try {
            if (at2.d(e, inputStream)) {
                return Typeface.createFromFile(e.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            e.delete();
        }
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File e = at2.e(context);
        if (e == null) {
            return null;
        }
        try {
            if (at2.c(e, resources, i)) {
                return Typeface.createFromFile(e.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            e.delete();
        }
    }

    protected bp0.b g(bp0.b[] bVarArr, int i) {
        return (bp0.b) e(bVarArr, i, new a());
    }
}
