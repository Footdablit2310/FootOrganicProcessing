package com.footdablit2310.footorganicprocessing.registry;

import net.neoforged.neoforge.fluids.BaseFlowingFluid;

public final class ModFluidProperties {

    public static final BaseFlowingFluid.Properties SYNGAS_PROPS =
            new BaseFlowingFluid.Properties(
                    ModFluids.SYNGAS.type(),
                    ModFluids.SYNGAS.source(),
                    ModFluids.SYNGAS.flowing()
            );

    public static final BaseFlowingFluid.Properties BIO_OIL_PROPS =
            new BaseFlowingFluid.Properties(
                    ModFluids.BIO_OIL.type(),
                    ModFluids.BIO_OIL.source(),
                    ModFluids.BIO_OIL.flowing()
            );

    public static final BaseFlowingFluid.Properties AROMATICS_PROPS =
            new BaseFlowingFluid.Properties(
                    ModFluids.AROMATICS.type(),
                    ModFluids.AROMATICS.source(),
                    ModFluids.AROMATICS.flowing()
            );

    public static final BaseFlowingFluid.Properties LIGHT_HC_PROPS =
            new BaseFlowingFluid.Properties(
                    ModFluids.LIGHT_HC.type(),
                    ModFluids.LIGHT_HC.source(),
                    ModFluids.LIGHT_HC.flowing()
            );

    public static final BaseFlowingFluid.Properties HYDROCARBONS_PROPS =
            new BaseFlowingFluid.Properties(
                    ModFluids.HYDROCARBONS.type(),
                    ModFluids.HYDROCARBONS.source(),
                    ModFluids.HYDROCARBONS.flowing()
            );

    public static final BaseFlowingFluid.Properties CRACKED_GAS_PROPS =
            new BaseFlowingFluid.Properties(
                    ModFluids.CRACKED_GAS.type(),
                    ModFluids.CRACKED_GAS.source(),
                    ModFluids.CRACKED_GAS.flowing()
            );

    public static final BaseFlowingFluid.Properties TAR_PROPS =
            new BaseFlowingFluid.Properties(
                    ModFluids.TAR.type(),
                    ModFluids.TAR.source(),
                    ModFluids.TAR.flowing()
            );

    public static final BaseFlowingFluid.Properties METHANOL_PROPS =
            new BaseFlowingFluid.Properties(
                    ModFluids.METHANOL.type(),
                    ModFluids.METHANOL.source(),
                    ModFluids.METHANOL.flowing()
            );

    private ModFluidProperties() {}
}
