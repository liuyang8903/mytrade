package net.metaquotes.channels;

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class f1 {
    private WeakReference a = new WeakReference(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        void a(String str);
    }

    public void a(a aVar) {
        this.a = new WeakReference(aVar);
    }

    public void b(String str) {
        a aVar = (a) this.a.get();
        if (aVar != null) {
            aVar.a(str);
        }
    }
}
