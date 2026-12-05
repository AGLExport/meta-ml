# meta-ml

meta-ml is a Yocto Project layer that provides recipes for machine learning libraries, inference engines, tools, and models.

It is compatible with Yocto Project Wrynose (6.0.x).

To use ExecuTorch, meta-python-ai(https://github.com/zboszor/meta-python-ai.git) is required.

***

## Features

### Available libraries

- __ARM ComputeLibrary (ACL)__: v53.3.2
- __ARM NN__: v26.07
- __ExecuTorch__: v1.6.0
- __llama.cpp__: v1.1.0
- __onednn__: v3.14.2

#### Recipes for required dependencies

- __buck2__: 2026.11.15 (Required by ExecuTorch, prebuilt x86-64 binaries)
- __flatbuffers__: 24.3.25 (Required by ExecuTorch, compat version)


### Available models

#### For llama

- __gemma-2-2b-jpn-it-Q3_K_M model__: https://huggingface.co/wamo2351/gemma-2-2b-jpn-it-Q3_K_M
- __gemma-4-E2B-it-GGUF model__: https://huggingface.co/unsloth/gemma-4-E2B-it-GGUF
- __Qwen3.5-4B-UD-Q4_K_XL model__: https://huggingface.co/unsloth/Qwen3.5-4B-GGUF

***

## Note on PyTorch

- Now that aarch64 version of wheel is available via PyPI, PyTorch recipe has been dropped.
