package defpackage;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ku1 extends q {
    @Override // defpackage.q
    public Random d() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        v11.d(current, "current(...)");
        return current;
    }
}
