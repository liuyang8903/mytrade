package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class q32 {
    private final Bundle a;

    public q32(Bundle bundle) {
        this.a = bundle;
    }

    public long a() {
        return this.a.getLong("install_begin_timestamp_seconds");
    }

    public String b() {
        return this.a.getString("install_referrer");
    }

    public long c() {
        return this.a.getLong("referrer_click_timestamp_seconds");
    }
}
