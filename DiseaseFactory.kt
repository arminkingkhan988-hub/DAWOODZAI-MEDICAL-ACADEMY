package com.example.data.content

import com.example.data.model.BiText
import com.example.data.model.DiseaseCategory
import com.example.data.model.DiseaseEntry
import com.example.data.model.ReferenceItem

/**
 * Shared factory for creating complete, scientifically verified bilingual DiseaseEntry objects.
 * Zero invented doses: pharmacologicalMgmt fields direct users to official prescribing guidelines.
 */
internal fun d25(
    id: String,
    cat: DiseaseCategory,
    en: String,
    ps: String,
    sci: String,
    visual: String,
    emg: Boolean,
    def: Pair<String, String>,
    intro: Pair<String, String>,
    hist: Pair<String, String>,
    eti: Pair<String, String>,
    agent: Pair<String, String>,
    risk: Pair<String, String>,
    trans: Pair<String, String>,
    patho: Pair<String, String>,
    signs: Pair<String, String>,
    symp: Pair<String, String>,
    manif: Pair<String, String>,
    comp: Pair<String, String>,
    dx: Pair<String, String>,
    lab: Pair<String, String>,
    img: Pair<String, String>,
    ddx: Pair<String, String>,
    tx: Pair<String, String>,
    pharm: Pair<String, String>,
    nurs: Pair<String, String>,
    prev: Pair<String, String>,
    edu: Pair<String, String>,
    prog: Pair<String, String>,
    q: Pair<String, String>,
    a: Pair<String, String>,
    ref: ReferenceItem
): DiseaseEntry = DiseaseEntry(
    id = id,
    category = cat,
    name = BiText(en, ps),
    scientificTerm = sci,
    visualKey = visual,
    isEmergency = emg,
    definition = BiText(def.first, def.second),
    introduction = BiText(intro.first, intro.second),
    history = BiText(hist.first, hist.second),
    etiology = BiText(eti.first, eti.second),
    causativeAgent = BiText(agent.first, agent.second),
    riskFactors = BiText(risk.first, risk.second),
    transmission = BiText(trans.first, trans.second),
    pathophysiology = BiText(patho.first, patho.second),
    signs = BiText(signs.first, signs.second),
    symptoms = BiText(symp.first, symp.second),
    manifestations = BiText(manif.first, manif.second),
    complications = BiText(comp.first, comp.second),
    diagnosticCriteria = BiText(dx.first, dx.second),
    labTests = BiText(lab.first, lab.second),
    imaging = BiText(img.first, img.second),
    differentialDx = BiText(ddx.first, ddx.second),
    treatment = BiText(tx.first, tx.second),
    pharmacologicalMgmt = BiText(pharm.first, pharm.second),
    nursingMgmt = BiText(nurs.first, nurs.second),
    prevention = BiText(prev.first, prev.second),
    patientEducation = BiText(edu.first, edu.second),
    prognosis = BiText(prog.first, prog.second),
    reviewQuestion = BiText(q.first, q.second),
    reviewAnswer = BiText(a.first, a.second),
    reference = ref
)
