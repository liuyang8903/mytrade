package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class id2 {
    private final Bundle a;

    public id2(Bundle bundle) {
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
