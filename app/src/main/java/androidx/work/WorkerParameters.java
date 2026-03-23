package androidx.work;

import android.net.Network;
import defpackage.hn2;
import defpackage.ip0;
import defpackage.p43;
import defpackage.wx1;
import defpackage.z70;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class WorkerParameters {
    private UUID a;
    private b b;
    private Set c;
    private a d;
    private int e;
    private Executor f;
    private z70 g;
    private hn2 h;
    private p43 i;
    private wx1 j;
    private ip0 k;
    private int l;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    public WorkerParameters(UUID uuid, b bVar, Collection collection, a aVar, int i, int i2, Executor executor, z70 z70Var, hn2 hn2Var, p43 p43Var, wx1 wx1Var, ip0 ip0Var) {
        this.a = uuid;
        this.b = bVar;
        this.c = new HashSet(collection);
        this.d = aVar;
        this.e = i;
        this.l = i2;
        this.f = executor;
        this.g = z70Var;
        this.h = hn2Var;
        this.i = p43Var;
        this.j = wx1Var;
        this.k = ip0Var;
    }

    public Executor a() {
        return this.f;
    }

    public ip0 b() {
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

    public hn2 f() {
        return this.h;
    }

    public z70 g() {
        return this.g;
    }

    public p43 h() {
        return this.i;
    }
}
