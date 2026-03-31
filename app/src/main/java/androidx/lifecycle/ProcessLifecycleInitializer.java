package androidx.lifecycle;

import android.content.Context;
import androidx.lifecycle.t;
import defpackage.j20;
import defpackage.k61;
import defpackage.ob1;
import defpackage.y41;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements y41 {
    @Override // defpackage.y41
    public List a() {
        return j20.j();
    }

    @Override // defpackage.y41
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ob1 b(Context context) {
        k61.e(context, "context");
        androidx.startup.a e = androidx.startup.a.e(context);
        k61.d(e, "getInstance(...)");
        if (!e.g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        k.a(context);
        t.b bVar = t.u;
        bVar.b(context);
        return bVar.a();
    }
}
