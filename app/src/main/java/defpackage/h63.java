package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import defpackage.xs0;
import defpackage.ys0;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class h63 {
    private ConcurrentHashMap a = new ConcurrentHashMap();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements b {
        a() {
        }

        @Override // h63.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int a(ys0.b bVar) {
            return bVar.g();
        }

        @Override // h63.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(ys0.b bVar) {
            return bVar.h();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private interface b {
        int a(Object obj);

        boolean b(Object obj);
    }

    h63() {
    }

    private static Object f(Object[] objArr, int i, b bVar) {
        return g(objArr, (i & 1) == 0 ? 400 : 700, (i & 2) != 0, bVar);
    }

    private static Object g(Object[] objArr, int i, boolean z, b bVar) {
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

    public abstract Typeface a(Context context, xs0.c cVar, Resources resources, int i);

    public abstract Typeface b(Context context, CancellationSignal cancellationSignal, ys0.b[] bVarArr, int i);

    public Typeface c(Context context, CancellationSignal cancellationSignal, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    protected Typeface d(Context context, InputStream inputStream) {
        File e = i63.e(context);
        if (e == null) {
            return null;
        }
        try {
            if (i63.d(e, inputStream)) {
                return Typeface.createFromFile(e.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            e.delete();
        }
    }

    public Typeface e(Context context, Resources resources, int i, String str, int i2) {
        File e = i63.e(context);
        if (e == null) {
            return null;
        }
        try {
            if (i63.c(e, resources, i)) {
                return Typeface.createFromFile(e.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            e.delete();
        }
    }

    protected ys0.b h(ys0.b[] bVarArr, int i) {
        return (ys0.b) f(bVarArr, i, new a());
    }
}
