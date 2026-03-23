package net.metaquotes.metatrader4.ui.settings;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class d {
    private final long a;
    private final int b;
    private final List c;

    public d(long j, int i, List list) {
        this.a = j;
        this.b = i;
        this.c = list == null ? new ArrayList() : list;
    }

    public long a() {
        return this.a;
    }

    public List b() {
        return this.c;
    }

    public int c() {
        return this.b;
    }
}
