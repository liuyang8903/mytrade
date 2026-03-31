package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ul extends n71 {
    public ul(long j) {
        this(new Bundle());
        this.d.putLong("CHAT_ID", j);
        c(bb2.a);
    }

    public long e() {
        return this.d.getLong("CHAT_ID");
    }

    public ul(Bundle bundle) {
        super(bundle);
    }
}
