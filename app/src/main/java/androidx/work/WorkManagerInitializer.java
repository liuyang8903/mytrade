package androidx.work;

import android.content.Context;
import androidx.work.a;
import defpackage.e91;
import defpackage.i33;
import defpackage.o01;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class WorkManagerInitializer implements o01 {
    private static final String a = e91.i("WrkMgrInitializer");

    @Override // defpackage.o01
    public List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.o01
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public i33 b(Context context) {
        e91.e().a(a, "Initializing WorkManager with default configuration.");
        i33.g(context, new a.C0054a().a());
        return i33.e(context);
    }
}
