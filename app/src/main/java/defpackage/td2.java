package defpackage;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class td2 {
    public static Set a(Set set) {
        v11.e(set, "builder");
        return ((pd2) set).h();
    }

    public static Set b() {
        return new pd2();
    }

    public static Set c(Object obj) {
        Set singleton = Collections.singleton(obj);
        v11.d(singleton, "singleton(...)");
        return singleton;
    }
}
