package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.util.LruCache;
import defpackage.kj1;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import okio.Segment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ld3 {
    private LruCache a;
    private Set b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends LruCache {
        a(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean z, String str, BitmapDrawable bitmapDrawable, BitmapDrawable bitmapDrawable2) {
            ld3.this.b.add(new SoftReference(bitmapDrawable.getBitmap()));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, BitmapDrawable bitmapDrawable) {
            int e = ld3.e(bitmapDrawable) / Segment.SHARE_MINIMUM;
            if (e == 0) {
                return 1;
            }
            return e;
        }
    }

    public ld3(Context context) {
        f(context);
    }

    public static int e(BitmapDrawable bitmapDrawable) {
        return bitmapDrawable.getBitmap().getAllocationByteCount();
    }

    private void f(Context context) {
        this.b = Collections.synchronizedSet(new HashSet());
        kj1 a2 = new kj1.a(context).a();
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
