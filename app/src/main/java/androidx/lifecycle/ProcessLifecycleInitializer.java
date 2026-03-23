package androidx.lifecycle;

import android.content.Context;
import androidx.lifecycle.t;
import defpackage.j10;
import defpackage.o01;
import defpackage.p61;
import defpackage.v11;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements o01 {
    @Override // defpackage.o01
    public List a() {
        return j10.h();
    }

    @Override // defpackage.o01
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public p61 b(Context context) {
        v11.e(context, "context");
        androidx.startup.a e = androidx.startup.a.e(context);
        v11.d(e, "getInstance(...)");
        if (!e.g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        k.a(context);
        t.b bVar = t.u;
        bVar.b(context);
        return bVar.a();
    }
}
