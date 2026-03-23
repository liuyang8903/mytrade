package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class x01 {
    private final c a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private interface c {
        Uri a();

        void b();

        Uri c();

        ClipDescription d();

        Object e();
    }

    public x01(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.a = new a(uri, clipDescription, uri2);
        } else {
            this.a = new b(uri, clipDescription, uri2);
        }
    }

    public static x01 f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new x01(new a(obj));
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class a implements c {
        final InputContentInfo a;

        a(Object obj) {
            this.a = (InputContentInfo) obj;
        }

        @Override // x01.c
        public Uri a() {
            return this.a.getContentUri();
        }

        @Override // x01.c
        public void b() {
            this.a.requestPermission();
        }

        @Override // x01.c
        public Uri c() {
            return this.a.getLinkUri();
        }

        @Override // x01.c
        public ClipDescription d() {
            return this.a.getDescription();
        }

        @Override // x01.c
        public Object e() {
            return this.a;
        }

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    private x01(c cVar) {
        this.a = cVar;
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static final class b implements c {
        private final Uri a;
        private final ClipDescription b;
        private final Uri c;

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.a = uri;
            this.b = clipDescription;
            this.c = uri2;
        }

        @Override // x01.c
        public Uri a() {
            return this.a;
        }

        @Override // x01.c
        public Uri c() {
            return this.c;
        }

        @Override // x01.c
        public ClipDescription d() {
            return this.b;
        }

        @Override // x01.c
        public Object e() {
            return null;
        }

        @Override // x01.c
        public void b() {
        }
    }
}
