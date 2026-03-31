package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class i51 {
    private final c a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private interface c {
        Uri a();

        void b();

        Uri c();

        ClipDescription d();

        Object e();
    }

    public i51(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.a = new a(uri, clipDescription, uri2);
        } else {
            this.a = new b(uri, clipDescription, uri2);
        }
    }

    public static i51 f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new i51(new a(obj));
        }
        return null;
    }

    public Uri a() {
        return this.a.a();
    }

    public ClipDescription b() {
        return this.a.d();
    }

    public Uri c() {
        return this.a.c();
    }

    public void d() {
        this.a.b();
    }

    public Object e() {
        return this.a.e();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a implements c {
        final InputContentInfo a;

        a(Object obj) {
            this.a = (InputContentInfo) obj;
        }

        @Override // i51.c
        public Uri a() {
            return this.a.getContentUri();
        }

        @Override // i51.c
        public void b() {
            this.a.requestPermission();
        }

        @Override // i51.c
        public Uri c() {
            return this.a.getLinkUri();
        }

        @Override // i51.c
        public ClipDescription d() {
            return this.a.getDescription();
        }

        @Override // i51.c
        public Object e() {
            return this.a;
        }

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    private i51(c cVar) {
        this.a = cVar;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class b implements c {
        private final Uri a;
        private final ClipDescription b;
        private final Uri c;

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.a = uri;
            this.b = clipDescription;
            this.c = uri2;
        }

        @Override // i51.c
        public Uri a() {
            return this.a;
        }

        @Override // i51.c
        public Uri c() {
            return this.c;
        }

        @Override // i51.c
        public ClipDescription d() {
            return this.b;
        }

        @Override // i51.c
        public Object e() {
            return null;
        }

        @Override // i51.c
        public void b() {
        }
    }
}
