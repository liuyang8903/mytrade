package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ys0 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class b {
        private final Uri a;
        private final int b;
        private final int c;
        private final boolean d;
        private final String e;
        private final int f;

        public b(Uri uri, int i, int i2, boolean z, int i3) {
            this(uri, i, i2, z, null, i3);
        }

        static b a(Uri uri, int i, int i2, boolean z, int i3) {
            return new b(uri, i, i2, z, i3);
        }

        public int b() {
            return this.f;
        }

        public String c() {
            if (i()) {
                return this.a.getAuthority();
            }
            return null;
        }

        public int d() {
            return this.b;
        }

        public Uri e() {
            return this.a;
        }

        public String f() {
            return this.e;
        }

        public int g() {
            return this.c;
        }

        public boolean h() {
            return this.d;
        }

        public boolean i() {
            return Objects.equals(this.a.getScheme(), "systemfont");
        }

        public b(Uri uri, int i, int i2, boolean z, String str, int i3) {
            this.a = (Uri) b52.g(uri);
            this.b = i;
            this.c = i2;
            this.d = z;
            this.e = str;
            this.f = i3;
        }

        public b(String str, String str2) {
            this.a = new Uri.Builder().scheme("systemfont").authority(str).build();
            this.b = 0;
            this.c = 400;
            this.d = false;
            this.e = str2;
            this.f = 0;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class c {
        public abstract void a(int i);

        public abstract void b(Typeface typeface);
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return a63.b(context, cancellationSignal, bVarArr, 0);
    }

    public static a b(Context context, CancellationSignal cancellationSignal, qs0 qs0Var) {
        List a2;
        a2 = ss0.a(new Object[]{qs0Var});
        return ps0.e(context, a2, cancellationSignal);
    }

    public static Typeface c(Context context, List list, int i, boolean z, int i2, Handler handler, c cVar) {
        yi yiVar = new yi(cVar, ce2.b(handler));
        if (!z) {
            return ts0.d(context, list, i, null, yiVar);
        }
        if (list.size() <= 1) {
            return ts0.e(context, (qs0) list.get(0), yiVar, i, i2);
        }
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a {
        private final int a;
        private final List b;

        public a(int i, b[] bVarArr) {
            this.a = i;
            this.b = Collections.singletonList(bVarArr);
        }

        static a a(int i, List list) {
            return new a(i, list);
        }

        static a b(int i, b[] bVarArr) {
            return new a(i, bVarArr);
        }

        public b[] c() {
            return (b[]) this.b.get(0);
        }

        public List d() {
            return this.b;
        }

        public int e() {
            return this.a;
        }

        boolean f() {
            return this.b.size() > 1;
        }

        a(int i, List list) {
            this.a = i;
            this.b = list;
        }
    }
}
