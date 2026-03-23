package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class cl extends r21 {
    public cl(long j) {
        this(new Bundle());
        this.d.putLong("CHAT_ID", j);
        c(r12.a);
    }

    public long e() {
        return this.d.getLong("CHAT_ID");
    }

    public cl(Bundle bundle) {
        super(bundle);
    }
}
