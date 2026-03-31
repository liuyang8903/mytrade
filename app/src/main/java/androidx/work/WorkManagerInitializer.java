package androidx.work;

import android.content.Context;
import androidx.work.a;
import defpackage.ei3;
import defpackage.ge1;
import defpackage.y41;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class WorkManagerInitializer implements y41 {
    private static final String a = ge1.i("WrkMgrInitializer");

    @Override // defpackage.y41
    public List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.y41
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ei3 b(Context context) {
        ge1.e().a(a, "Initializing WorkManager with default configuration.");
        ei3.g(context, new a.C0053a().a());
        return ei3.e(context);
    }
}
