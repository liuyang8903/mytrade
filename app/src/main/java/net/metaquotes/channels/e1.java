package net.metaquotes.channels;

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class e1 {
    private WeakReference a = new WeakReference(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
