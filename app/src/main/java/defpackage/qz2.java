package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.util.LruCache;
import defpackage.ud1;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class qz2 {
    private LruCache a;
    private Set b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends LruCache {
        a(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean z, String str, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            qz2.this.b.add(new SoftReference(bitmapDrawable.getBitmap()));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, BitmapDrawable bitmapDrawable) {
            int e = qz2.e(bitmapDrawable) / 1024;
            if (e == 0) {
                return 1;
            }
            return e;
        }
    }

    public qz2(Context context) {
        f(context);
    }

    public static int e(BitmapDrawable bitmapDrawable) {
        return bitmapDrawable.getBitmap().getAllocationByteCount();
    }

    private void f(Context context) {
        this.b = Collections.synchronizedSet(new HashSet());
        ud1 a2 = new ud1.a(context).a();
        int a3 = a2.a();
        if (a3 <= 0) {
            a3 = a2.c();
        }
        this.a = new a(a3);
    }

    public void b(String str, BitmapDrawable bitmapDrawable) {
        LruCache lruCache;
        if (str == null || bitmapDrawable == null || (lruCache = this.a) == null) {
            return;
        }
        lruCache.put(str, bitmapDrawable);
    }

    public void c() {
        LruCache lruCache = this.a;
        if (lruCache != null) {
            lruCache.evictAll();
        }
    }

    public BitmapDrawable d(String str) {
        LruCache lruCache = this.a;
        if (lruCache != null) {
            return (BitmapDrawable) lruCache.get(str);
        }
        return null;
    }
}
