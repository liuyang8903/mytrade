package defpackage;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class vo2 {
    public static Set a(Set set) {
        k61.e(set, "builder");
        return ((ro2) set).f();
    }

    public static Set b() {
        return new ro2();
    }

    public static Set c(Object obj) {
        Set singleton = Collections.singleton(obj);
        k61.d(singleton, "singleton(...)");
        return singleton;
    }
}
