package defpackage;

import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class gr2 extends tg0 {
    private Context b;
    private Uri c;

    gr2(tg0 tg0Var, Context context, Uri uri) {
        super(tg0Var);
        this.b = context;
        this.c = uri;
    }

    @Override // defpackage.tg0
    public String b() {
        return ug0.b(this.b, this.c);
    }

    @Override // defpackage.tg0
    public String c() {
        return ug0.d(this.b, this.c);
    }
}
