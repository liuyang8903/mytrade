package defpackage;

import android.app.job.JobInfo;
import android.net.NetworkRequest;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class jy2 {
    public static final void a(JobInfo.Builder builder, NetworkRequest networkRequest) {
        k61.e(builder, "builder");
        builder.setRequiredNetwork(networkRequest);
    }
}
