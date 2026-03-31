package androidx.work;

import android.net.Network;
import defpackage.a72;
import defpackage.f90;
import defpackage.ft0;
import defpackage.kz2;
import defpackage.tk3;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class WorkerParameters {
    private UUID a;
    private b b;
    private Set c;
    private a d;
    private int e;
    private Executor f;
    private f90 g;
    private kz2 h;
    private tk3 i;
    private a72 j;
    private ft0 k;
    private int l;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a {
        public List a;
        public List b;
        public Network c;

        public a() {
            List list = Collections.EMPTY_LIST;
            this.a = list;
            this.b = list;
        }
    }

    public WorkerParameters(UUID uuid, b bVar, Collection collection, a aVar, int i, int i2, Executor executor, f90 f90Var, kz2 kz2Var, tk3 tk3Var, a72 a72Var, ft0 ft0Var) {
        this.a = uuid;
        this.b = bVar;
        this.c = new HashSet(collection);
        this.d = aVar;
        this.e = i;
        this.l = i2;
        this.f = executor;
        this.g = f90Var;
        this.h = kz2Var;
        this.i = tk3Var;
        this.j = a72Var;
        this.k = ft0Var;
    }

    public Executor a() {
        return this.f;
    }

    public ft0 b() {
        return this.k;
    }

    public UUID c() {
        return this.a;
    }

    public b d() {
        return this.b;
    }

    public int e() {
        return this.e;
    }

    public kz2 f() {
        return this.h;
    }

    public f90 g() {
        return this.g;
    }

    public tk3 h() {
        return this.i;
    }
}
